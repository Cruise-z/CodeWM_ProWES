"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game flow, including initializing game components,
handling the main game loop, and coordinating interactions between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, coordinates interactions between
    game entities, and controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running: bool = False
        self.lives: int = 3
        
    def _initialize_bricks(self) -> None:
        """Initialize the bricks at the top of the screen."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width: float = 75.0
        brick_height: float = 20.0
        brick_padding: float = 5.0
        rows: int = 5
        cols: int = 10
        
        # Calculate starting position to center the brick wall
        total_width: float = cols * (brick_width + brick_padding) - brick_padding
        start_x: float = (self.screen_width - total_width) / 2
        start_y: float = 50.0
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x: float = start_x + col * (brick_width + brick_padding)
                y: float = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle, including event processing,
        game state updates, and rendering.
        """
        self.running = True
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self._constrain_paddle()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up
        pygame.quit()
    
    def _constrain_paddle(self) -> None:
        """Keep the paddle within the screen boundaries."""
        paddle_bounds = self.paddle.get_bounds()
        
        # Constrain left edge
        if paddle_bounds[0] < 0:
            self.paddle.x = 0
        
        # Constrain right edge
        if paddle_bounds[2] > self.screen_width:
            self.paddle.x = self.screen_width - self.paddle.width
    
    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision handling."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        self._handle_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if check_collision(self.ball, brick):
                handle_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle first collision per frame
        
        # Check if ball is below paddle (lose life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                # Game over logic would go here
                pass
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
    
    def _handle_wall_collisions(self) -> None:
        """Handle collisions with screen walls."""
        # Left and right walls
        if self.ball.x - self.ball.radius < 0 or self.ball.x + self.ball.radius > self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.y - self.ball.radius < 0:
            self.ball.bounce('vertical')
    
    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Update display
        pygame.display.flip()