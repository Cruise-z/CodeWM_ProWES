"""
Game lifecycle orchestration for the Brick Breaker game.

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
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes components, and runs
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game objects
        self._ball = Ball(screen_width // 2, screen_height // 2, 10, 10)
        self._paddle = Paddle(screen_width // 2 - 40, screen_height - 30, 80, 10)
        self._bricks: List[Brick] = []
        self._score = Score()
        
        # Create bricks (example layout)
        self._create_bricks()
        
        # Set total bricks for score tracking
        self._score.set_total_bricks(len(self._bricks))
        
        # Game state
        self._running = False
        self._clock = pygame.time.Clock()

    @property
    def ball(self) -> Ball:
        """
        Get the game ball.
        
        Returns:
            The Ball instance
        """
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """
        Get the game paddle.
        
        Returns:
            The Paddle instance
        """
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """
        Get the list of bricks.
        
        Returns:
            List of Brick instances
        """
        return self._bricks

    @property
    def score(self) -> Score:
        """
        Get the score tracker.
        
        Returns:
            The Score instance
        """
        return self._score

    def _create_bricks(self) -> None:
        """
        Create a grid of bricks for the game.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self._screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self._bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """
        Handle Pygame events such as quitting and paddle movement.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self._ball.move()
        
        # Handle ball collision with walls
        if self._ball.rect.left <= 0 or self._ball.rect.right >= self._screen_width:
            self._ball.bounce("horizontal")
        if self._ball.rect.top <= 0:
            self._ball.bounce("vertical")
            
        # Handle ball collision with paddle
        handle_ball_paddle_collision(self._ball, self._paddle)
        
        # Handle ball collision with bricks
        for brick in self._bricks[:]:  # Iterate over a copy to allow removal during iteration
            if handle_ball_brick_collision(self._ball, brick):
                # Update score when brick is destroyed
                self._score.increment_bricks_destroyed()
                self._score.update(10)
                # Remove destroyed brick from list
                self._bricks.remove(brick)
                
        # Check if ball fell below paddle
        if self._ball.rect.top > self._screen_height:
            self._score.lose_life()
            # Reset ball position
            self._ball = Ball(self._screen_width // 2, self._screen_height // 2, 10, 10)
            
        # Check win condition
        if self._score.is_win():
            print("Congratulations! You won!")
            self._running = False
            
        # Check game over condition
        if self._score.is_game_over():
            print("Game Over! You lost.")
            self._running = False

    def _handle_user_input(self) -> None:
        """
        Handle user input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self._paddle.move(-10)
        if keys[pygame.K_RIGHT]:
            self._paddle.move(10)

    def _render(self) -> None:
        """
        Render all game objects to the screen.
        """
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.rect(self._screen, (255, 255, 255), self._ball.rect)
        
        # Draw paddle
        pygame.draw.rect(self._screen, (255, 255, 255), self._paddle.rect)
        
        # Draw bricks
        for brick in self._bricks:
            if brick.is_active:
                pygame.draw.rect(self._screen, (255, 0, 0), brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self._score.lives}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        self._screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and continues running until the game
        is exited or ends due to win/loss conditions.
        """
        self._running = True
        
        while self._running:
            # Handle events
            self._handle_events()
            
            # Handle user input
            self._handle_user_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(60)
        
        # Clean up
        pygame.quit()