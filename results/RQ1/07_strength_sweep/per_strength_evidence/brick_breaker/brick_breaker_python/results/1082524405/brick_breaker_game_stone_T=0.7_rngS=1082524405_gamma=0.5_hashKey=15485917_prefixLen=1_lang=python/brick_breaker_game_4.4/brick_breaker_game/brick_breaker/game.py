"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game loop,
manages game entities, and handles game state transitions.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        self._should_exit = lambda: False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        while self.running and not self._should_exit():
            self._handle_events()
            self._update()
            self._render()
            self.clock.tick(60)

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        self.score.check_win_condition(self.bricks)
        
        # Check loss condition
        if self.ball.rect.bottom > self.screen_height:
            self.score.lose_life()
            
        # Check if game is over
        if self.score.game_over:
            self.running = False

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, 
            self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect, 
                    brick.rect
                )
                if horizontal_bounce or vertical_bounce:
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                    brick.destroy()
                    self.score.update()
        
        # Wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)

    def _render(self) -> None:
        """Render all game elements."""
        self.screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw win/lose message
        if self.score.win:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        elif self.score.game_over:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(lose_text, text_rect)
        
        pygame.display.flip()