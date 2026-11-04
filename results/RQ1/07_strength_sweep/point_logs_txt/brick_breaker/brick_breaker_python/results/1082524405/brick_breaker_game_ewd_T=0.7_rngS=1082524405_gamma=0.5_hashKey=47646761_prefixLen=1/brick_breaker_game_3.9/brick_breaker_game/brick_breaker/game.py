"""
Game module for the Brick Breaker game.

This module orchestrates the game lifecycle, managing the main game loop
and coordinating interactions between game entities.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import detect_collision, handle_ball_paddle_collision, handle_ball_brick_collision, handle_wall_collision
from brick_breaker.score import Score


class Game:
    """
    Main game class that manages the game lifecycle and entity interactions.
    
    This class controls the overall game flow, including initializing game 
    objects, running the main game loop, and handling game state changes.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the bricks at the top of the screen."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick properties
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                
                # Create brick with alternating colors
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        and renders the game frame by frame until the game is exited.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle within screen bounds
            self.paddle.clamp_to_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Draw everything
            self._draw()
            
            # Cap the frame rate
            clock.tick(60)
            
        # Quit Pygame when the game loop ends
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Wall collisions
        handle_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Ball-paddle collision
        if detect_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and detect_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(brick)
                break  # Only handle one collision per frame for simplicity

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Update the display
        pygame.display.flip()