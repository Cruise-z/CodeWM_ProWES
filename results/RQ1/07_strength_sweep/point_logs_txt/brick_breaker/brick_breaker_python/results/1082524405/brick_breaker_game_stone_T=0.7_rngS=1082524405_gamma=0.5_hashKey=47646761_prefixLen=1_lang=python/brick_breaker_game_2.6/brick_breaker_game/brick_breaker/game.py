"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and integrating all game components.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class manages the game state, updates game components,
    handles collisions, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with default screen size and components.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.game_over = False
        self.win = False
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles events, updates game state, and renders the game
        until the game is over (win or lose).
        """
        running = True
        
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Check wall collisions
            wall_collisions = wall_collision(
                self.ball.rect,
                self.screen_width,
                self.screen_height
            )
            
            # Handle wall collisions
            if wall_collisions['left'] or wall_collisions['right']:
                self.ball.bounce('x')
            if wall_collisions['top']:
                self.ball.bounce('y')
            if wall_collisions['bottom']:
                # Lose a life
                self.lives -= 1
                if self.lives <= 0:
                    self.game_over = True
                else:
                    # Reset ball position
                    self.ball.x = self.screen_width // 2
                    self.ball.y = self.screen_height // 2
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = -5.0
            
            # Check paddle collision
            if ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce('y')
            
            # Check brick collisions
            bricks_to_destroy = []
            for brick in self.bricks:
                if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                    bricks_to_destroy.append(brick)
                    self.ball.bounce('y')
                    self.score.update(10)
            
            # Destroy bricks
            for brick in bricks_to_destroy:
                brick.destroy()
            
            # Check win condition
            destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
            if self.score.is_win(destroyed_bricks, len(self.bricks)):
                self.win = True
                self.game_over = True
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        # Game over screen
        if self.win:
            font = pygame.font.Font(None, 72)
            text = font.render("YOU WIN!", True, (0, 255, 0))
        else:
            font = pygame.font.Font(None, 72)
            text = font.render("GAME OVER", True, (255, 0, 0))
        
        text_rect = text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
        self.screen.blit(text, text_rect)
        pygame.display.flip()
        
        # Wait a bit before closing
        pygame.time.wait(3000)
        pygame.quit()