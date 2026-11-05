"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height - 50)
        self.paddle = Paddle(screen_width / 2, screen_height - 20)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the game loop
        until the game is exited.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left')
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right')
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.running = False

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                brick.destroy()

    def _render(self, screen: pygame.Surface) -> None:
        """Render all game elements to the screen."""
        # Fill background
        screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()