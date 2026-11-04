"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, managing the main game loop,
updating game objects, and handling rendering.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game objects, handles collisions,
    and determines game states.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width (int): Width of the game window (default: 800).
            screen_height (int): Height of the game window (default: 600).
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height - 100)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick properties
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Assign different point values based on row
                points = (rows - row) * 10
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution cycle, including event processing,
        updating game state, and rendering.
        """
        self.running = True
        
        # Create clock for frame rate control
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Clamp paddle to screen bounds
            self.paddle.clamp_to_bounds(0, self.screen_width)
            
            # Update game objects
            self.update()
            
            # Render everything
            self.draw()
            
            # Control frame rate
            clock.tick(60)
            
        # Clean up
        pygame.quit()

    def update(self) -> None:
        """
        Update the game state.
        
        This method updates the positions of game objects and handles
        collision detection and response.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process one collision per frame for simplicity
        
        # Check for collision with paddle
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check if ball goes below paddle (simple lose condition)
        if self.ball.y > self.screen_height:
            self.running = False
            
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check if game is won
        if self.score.is_game_won(self.bricks):
            self.running = False

    def draw(self) -> None:
        """
        Draw all game objects to the screen.
        
        This method renders the ball, paddle, bricks, and score.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 255, 255),
                    (
                        brick.x,
                        brick.y,
                        brick.width,
                        brick.height
                    )
                )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (
                self.paddle.x,
                self.paddle.y,
                self.paddle.width,
                self.paddle.height
            )
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()