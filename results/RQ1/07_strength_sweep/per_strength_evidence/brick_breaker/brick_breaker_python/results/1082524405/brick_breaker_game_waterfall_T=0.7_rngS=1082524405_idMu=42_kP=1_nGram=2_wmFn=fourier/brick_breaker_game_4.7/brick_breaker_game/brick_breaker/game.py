"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinates between game entities,
and implements the core game logic including collision handling and scoring.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set max bricks for win condition
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
    
    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game outcome ('win' or 'lose')
        """
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self._update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()
        
        # Return game outcome
        if self.score.is_win():
            return "win"
        else:
            return "lose"
    
    def _update(self) -> None:
        """Update the game state."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        left_collision, right_collision, top_collision, bottom_collision = \
            handle_wall_collision(
                self.ball.rect, 
                self.screen_width, 
                self.screen_height
            )
        
        # Bounce off walls
        if left_collision or right_collision:
            self.ball.bounce(horizontal=True)
        if top_collision:
            self.ball.bounce(vertical=True)
        if bottom_collision:
            # Game over condition
            self.running = False
        
        # Handle paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
        
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.score.increment_destroyed_bricks()
                    self.score.update()
                    self.ball.bounce(vertical=True)
                    break  # Only one collision per frame
        
        # Check win condition
        if self.score.is_win():
            self.running = False
    
    def _draw(self, screen: pygame.Surface) -> None:
        """Draw all game elements."""
        # Draw the ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen, 
            (0, 255, 0), 
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    screen, 
                    (255, 0, 0), 
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))