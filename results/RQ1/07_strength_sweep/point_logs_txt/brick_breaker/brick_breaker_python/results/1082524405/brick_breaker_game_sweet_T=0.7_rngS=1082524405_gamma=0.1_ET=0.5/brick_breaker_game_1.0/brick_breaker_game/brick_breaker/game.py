"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, scoring, and game over conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects with default values."""
        # Create ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed=(4.0, -4.0)
        )
        
        # Create paddle
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=6.0
        )
        
        # Create bricks
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks with different colors for each row
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=colors[row]
                )
                self.bricks.append(brick)
        
        # Create score tracker
        self.score = Score(initial_score=0, max_lives=3)
        self.score.set_total_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.visible and check_collision(self.ball, brick):
                self.ball.bounce(vertical=True)
                brick.destroy()
                self.score.update()
                self.score.destroy_brick()
                break
                
        # Handle ball falling below paddle
        if self.ball.rect.top > self.screen_height:
            self.score.lose_life()
            self.ball.reset_position(
                x=self.screen_width // 2,
                y=self.screen_height - 50
            )
            
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move paddle based on input
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)

    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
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
            if brick.visible:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the game is exited.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Cap the frame rate
            self.clock.tick(60)
            
            # Check for win/lose conditions
            if self.score.is_game_over():
                print("Game Over! You lost.")
                self.running = False
            elif self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
                
        # Quit Pygame
        pygame.quit()