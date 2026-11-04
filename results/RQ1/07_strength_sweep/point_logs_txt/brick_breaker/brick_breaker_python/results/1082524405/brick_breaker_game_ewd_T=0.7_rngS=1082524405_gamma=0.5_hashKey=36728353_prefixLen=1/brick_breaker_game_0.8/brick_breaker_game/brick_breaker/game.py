"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set up game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game state flags
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Set the maximum number of bricks for scoring
        self.score.set_max_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would be controlled by input)
        # For this implementation, we'll just keep it stationary
        # In a full implementation, this would be controlled by keyboard input
        
        # Keep paddle within screen bounds
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Check collisions
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal during iteration
            if not brick.is_destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.increment_destroyed_bricks()
                self.score.update(10)  # Add points for destroying a brick
        
        # Check for win condition
        if self.score.is_win():
            print("Congratulations! You've cleared all bricks!")
            self.running = False
        
        # Check for loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            print("Game Over! Ball fell off the screen.")
            self.running = False

    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events,
        updates game logic, and renders the display until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_entities()
            
            # Control game speed
            self.clock.tick(60)  # 60 FPS
        
        # Clean up
        pygame.quit()