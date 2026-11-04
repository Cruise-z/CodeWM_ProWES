"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the various game entities,
and handles the overall game state and flow.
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
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, updates game entities, handles
    collisions, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup screen
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self._ball = Ball(screen_width // 2, screen_height // 2, 10, 10)
        self._paddle = Paddle(screen_width // 2 - 40, screen_height - 30, 80, 10)
        self._bricks: List[Brick] = []
        self._score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set up game clock for consistent frame rate
        self._clock = pygame.time.Clock()
        
        # Game state flags
        self._running = False
        
    @property
    def ball(self) -> Ball:
        """
        Get the game's ball instance.
        
        Returns:
            The Ball instance used in the game
        """
        return self._ball
        
    @property
    def paddle(self) -> Paddle:
        """
        Get the game's paddle instance.
        
        Returns:
            The Paddle instance used in the game
        """
        return self._paddle
        
    @property
    def bricks(self) -> List[Brick]:
        """
        Get the list of bricks in the game.
        
        Returns:
            List of Brick instances in the game
        """
        return self._bricks
        
    @property
    def score(self) -> Score:
        """
        Get the game's score instance.
        
        Returns:
            The Score instance used in the game
        """
        return self._score
        
    def _initialize_bricks(self) -> None:
        """
        Initialize the brick layout for the game.
        
        Creates a grid of bricks at the top of the screen.
        """
        # Clear existing bricks
        self._bricks.clear()
        
        # Brick parameters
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
                brick = Brick(x, y, brick_width, brick_height)
                self._bricks.append(brick)
                
        # Set maximum score based on number of bricks
        self._score.set_max_score(len(self._bricks) * 10)
        
    def _handle_events(self) -> None:
        """
        Process pygame events such as keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
                
    def _handle_input(self) -> None:
        """
        Handle player input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self._paddle.move(-self._paddle._speed)
        if keys[pygame.K_RIGHT]:
            self._paddle.move(self._paddle._speed)
            
    def _update_game_state(self) -> None:
        """
        Update the game state including positions, collisions, and scoring.
        """
        # Move the ball
        self._ball.move()
        
        # Handle ball collision with walls
        if self._ball.rect.left <= 0 or self._ball.rect.right >= self._screen_width:
            self._ball.bounce("horizontal")
        if self._ball.rect.top <= 0:
            self._ball.bounce("vertical")
            
        # Handle ball collision with paddle
        if check_collision(self._ball, self._paddle):
            handle_ball_paddle_collision(self._ball, self._paddle)
            
        # Handle ball collision with bricks
        bricks_to_remove = []
        for brick in self._bricks:
            if brick.is_active and check_collision(self._ball, brick):
                handle_ball_brick_collision(self._ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self._score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self._bricks.remove(brick)
            
        # Check for win condition
        if self._score.is_win():
            self._running = False
            
        # Check for lose condition (ball falls below paddle)
        if self._ball.rect.bottom > self._screen_height:
            self._running = False
            
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.rect(self._screen, (255, 255, 255), self._ball.rect)
        
        # Draw paddle
        pygame.draw.rect(self._screen, (255, 255, 255), self._paddle.rect)
        
        # Draw bricks
        for brick in self._bricks:
            if brick.is_active:
                pygame.draw.rect(self._screen, (255, 0, 0), brick.rect)
                
        # Update display
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game and continues running until the game
        is explicitly stopped or the window is closed.
        """
        self._running = True
        
        while self._running:
            # Handle events
            self._handle_events()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(60)  # 60 FPS
            
        # Clean up Pygame
        pygame.quit()