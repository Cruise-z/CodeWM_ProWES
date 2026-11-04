"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision, handle_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks - simple grid layout
        self.bricks: List[Brick] = []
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
                # Alternate colors for visual appeal
                color = (
                    255 if row % 3 == 0 else 0,
                    255 if row % 3 == 1 else 0,
                    255 if row % 3 == 2 else 0
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score system
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game until the window is closed.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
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
        Update game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                break  # Only handle one collision per frame for simplicity
        
        # Check win condition
        if self.score.is_win():
            print("Congratulations! You won!")
            self.running = False

    def _render(self, screen) -> None:
        """
        Render the game state to the screen.
        
        Draws all game entities including ball, paddle, bricks, and score.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()