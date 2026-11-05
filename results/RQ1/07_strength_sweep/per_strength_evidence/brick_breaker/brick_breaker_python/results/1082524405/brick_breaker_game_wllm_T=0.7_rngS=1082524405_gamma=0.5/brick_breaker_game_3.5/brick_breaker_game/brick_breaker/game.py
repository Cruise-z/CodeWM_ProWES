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
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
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
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        self.score.set_max_points(len(self.bricks) * 10)
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game until the user quits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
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
            clock.tick(60)
            
        pygame.quit()

    def _update(self) -> None:
        """
        Update all game entities and handle collisions.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle
        self.paddle.move('left')  # Default movement, can be changed by input
        
        # Check wall collisions
        left_collision, right_collision, top_collision = wall_collision(
            self.ball, self.screen_width, self.screen_height
        )
        
        # Handle wall bounces
        if left_collision or right_collision:
            self.ball.bounce('horizontal')
        if top_collision:
            self.ball.bounce('vertical')
            
        # Check paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow modification
            if not brick.destroyed and ball_brick_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                
        # Check win condition
        if self.score.is_win():
            print("Congratulations! You won!")
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game entities to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Clear screen
        screen.fill((0, 0, 0))  # Black background
        
        # Draw ball
        pygame.draw.circle(
            screen, 
            self.ball.color, 
            (self.ball.rect.centerx, self.ball.rect.centery), 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(screen, self.paddle.color, self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()