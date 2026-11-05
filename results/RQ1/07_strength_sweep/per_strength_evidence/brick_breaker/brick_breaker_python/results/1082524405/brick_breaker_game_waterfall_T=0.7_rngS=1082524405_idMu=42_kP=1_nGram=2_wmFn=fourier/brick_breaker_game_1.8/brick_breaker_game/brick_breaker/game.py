"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score components to create a complete gameplay experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game components,
    and handles the overall game state and flow.
    """

    def __init__(self) -> None:
        """Initialize the game with all necessary components."""
        # Initialize Pygame
        pygame.init()
        
        # Game window settings
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Colors
        self.bg_color = (0, 0, 0)
        self.white = (255, 255, 255)
        
        # Game components
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set paddle boundaries
        self.paddle.set_boundaries(0, self.screen_width - self.paddle.width)
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = True
        self.clock = pygame.time.Clock()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the start of the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 50
        
        self.bricks = []
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """Handle Pygame events such as quitting and key presses."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Check for collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Check for collisions with bricks
        for brick in self.bricks[:]:  # Create a copy to allow modification during iteration
            if brick.alive and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(10)
                break  # Only handle first collision per frame
                
        # Check if ball went below the paddle (lose condition)
        if self.ball.y > self.screen_height:
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Clear screen
        self.screen.fill(self.bg_color)
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            self.white, 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen, 
            self.white, 
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, self.white)
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the game's execution cycle:
        - Handle events
        - Update game state
        - Render the display
        - Control frame rate
        """
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)  # 60 FPS

    def __del__(self) -> None:
        """Clean up Pygame resources when the game is destroyed."""
        pygame.quit()