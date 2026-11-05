"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_wall_collisions,
    handle_paddle_collision,
    handle_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the main game loop and game state management."""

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
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(
            screen_width // 2 - 50,
            screen_height - 50
        )
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and manages
        the game loop until the game ends.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running and not self.score.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self.ball.move()
            
            # Handle collisions
            handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            handle_paddle_collision(self.ball, self.paddle)
            
            # Check brick collisions
            for brick in self.bricks:
                if brick.destroyed:
                    continue
                    
                result = handle_brick_collision(self.ball, brick)
                if result is True:
                    self.score.update(10)
                    
                    # Check win condition
                    if all(brick.destroyed for brick in self.bricks):
                        self.score.win_game()
                        
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            self.clock.tick(60)  # Cap at 60 FPS
            
        # Game over - show win/lose message
        if self.score.win:
            message = "You Win!"
        else:
            message = "Game Over!"
            
        font = pygame.font.Font(None, 72)
        text = font.render(message, True, (255, 255, 255))
        text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
        
        self.screen.blit(text, text_rect)
        pygame.display.flip()
        
        # Wait a moment before quitting
        pygame.time.wait(3000)
        pygame.quit()