"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the various game entities,
and handles the overall game state management.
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
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, and scoring system.
    """
    
    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            width: Game window width (default: 800)
            height: Game window height (default: 600)
        """
        # Initialize game window dimensions
        self.width: int = width
        self.height: int = height
        
        # Initialize game entities
        self.ball: Ball = Ball(width // 2, height // 2)
        self.paddle: Paddle = Paddle(width // 2 - 50, height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.running: bool = False
        
    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick layout parameters
        brick_width: float = 75.0
        brick_height: float = 20.0
        brick_padding: float = 5.0
        rows: int = 5
        cols: int = 10
        
        # Calculate starting position to center the brick wall
        total_width: float = cols * (brick_width + brick_padding) - brick_padding
        start_x: float = (self.width - total_width) / 2
        start_y: float = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x: float = start_x + col * (brick_width + brick_padding)
                y: float = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game until the user closes the window or quits.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen: pygame.Surface = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        clock: pygame.time.Clock = pygame.time.Clock()
        
        # Mark game as running
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle continuous key presses for paddle movement
            keys: pygame.key.ScancodeWrapper = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up pygame resources
        pygame.quit()
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection, and game logic
        such as scoring and win/lose conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls and update ball direction
        self._handle_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks[:]:  # Create a copy to safely remove during iteration
            if check_collision(self.ball, brick):
                handle_collision(self.ball, brick)
                # Update score when brick is destroyed
                self.score.update(10)
                break  # Only handle first collision per frame
        
        # Check for lose condition (ball fell below paddle)
        if self.ball.y > self.height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position for next life
                self.ball.x = self.width // 2
                self.ball.y = self.height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
        
        # Check for win condition (all bricks destroyed)
        bricks_destroyed: int = sum(1 for brick in self.bricks if not brick.exists)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.running = False
    
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with game window walls.
        
        This method checks if the ball hits the edges of the window and
        reverses the appropriate velocity component.
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce('horizontal')
        
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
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
            (255, 255, 255),
            pygame.Rect(
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Update the display
        pygame.display.flip()