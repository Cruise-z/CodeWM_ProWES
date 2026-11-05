"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates all game entities,
and handles the overall game state management including collision detection
and scoring updates.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collisions
)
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
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score manager
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state flags
        self.running = False
        self.won = False
        self.lost = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes Pygame, sets up the game window, and manages
        the game state until the player wins, loses, or exits.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This method updates the ball position, checks for collisions
        with bricks and paddle, updates the score, and checks win/lose conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        bounce_direction = handle_wall_collisions(
            self.ball, 
            self.screen_width, 
            self.screen_height
        )
        if bounce_direction != 'none':
            self.ball.bounce(bounce_direction)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            collision_occurred, bounce_direction = handle_ball_brick_collision(
                self.ball, 
                brick
            )
            if collision_occurred:
                self.ball.bounce(bounce_direction)
                break  # Only process one collision per frame
        
        # Handle ball-paddle collisions
        collision_occurred, bounce_direction = handle_ball_paddle_collision(
            self.ball, 
            self.paddle
        )
        if collision_occurred:
            self.ball.bounce(bounce_direction)
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            self.won = True
            self.running = False
        
        # Check lose condition
        if self.score.is_lose(self.ball, self.screen_height):
            self.lost = True
            self.running = False

    def _render(self) -> None:
        """
        Render all game entities to the screen.
        
        Clears the screen, draws all bricks, the ball, and the paddle,
        then updates the display.
        """
        self.screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            self.ball.rect.center, 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message
        if self.won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            self.screen.blit(win_text, (self.screen_width//2 - 50, self.screen_height//2))
        elif self.lost:
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            self.screen.blit(lose_text, (self.screen_width//2 - 80, self.screen_height//2))
        
        pygame.display.flip()