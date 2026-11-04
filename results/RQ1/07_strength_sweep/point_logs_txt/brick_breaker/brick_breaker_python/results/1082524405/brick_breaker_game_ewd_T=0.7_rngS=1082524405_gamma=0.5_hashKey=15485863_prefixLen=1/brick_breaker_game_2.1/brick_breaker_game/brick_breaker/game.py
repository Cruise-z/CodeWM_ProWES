"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class handles game initialization, main game loop, and coordination
    of all game components including ball, paddle, bricks, and scoring.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game components
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game components
        self._initialize_game()
        
    def _initialize_game(self) -> None:
        """Initialize all game components."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
        # Create bricks
        self.bricks = []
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
        
        # Create score tracker
        self.score = Score()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handles events, updates game state,
        and renders the game screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            # Move paddle
            if self.paddle:
                self.paddle.move(direction)
                self.paddle.keep_in_bounds(self.screen_width)
                
            # Move ball
            if self.ball:
                self.ball.move()
                
            # Handle collisions
            if self.ball and self.paddle:
                handle_ball_paddle_collision(self.ball, self.paddle)
                
            # Handle brick collisions
            if self.ball:
                for brick in self.bricks:
                    if handle_ball_brick_collision(self.ball, brick):
                        break  # Only process one collision per frame
                        
            # Handle wall collisions
            if self.ball:
                handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
                
            # Update score
            if self.score:
                self.score.update(self.bricks)
                
            # Draw everything
            self._draw()
            
            # Cap the frame rate
            self.clock.tick(60)
            
        # Quit pygame when game ends
        pygame.quit()
        
    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                self.ball.get_center(),
                self.ball.radius
            )
            
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                self.paddle.rect
            )
            
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        if self.score:
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
        # Update display
        pygame.display.flip()