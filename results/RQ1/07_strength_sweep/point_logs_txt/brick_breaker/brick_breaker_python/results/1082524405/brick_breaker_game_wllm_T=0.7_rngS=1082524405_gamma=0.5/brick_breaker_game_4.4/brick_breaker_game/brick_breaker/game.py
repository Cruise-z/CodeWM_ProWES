"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score system.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_bounce_direction
from .score import Score


class Game:
    """Orchestrates the main game loop and game state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game entities
        self._ball = Ball(screen_width // 2, screen_height - 100)
        self._paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self._bricks: List[Brick] = []
        self._score = Score()
        
        # Create bricks
        self._create_bricks()
        
        # Game state
        self._lives = 3
        self._game_over = False
        self._game_won = False

    @property
    def ball(self) -> Ball:
        """Get the game's ball instance."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game's paddle instance."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the game's score instance."""
        return self._score

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        self._bricks = []
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y)
                self._bricks.append(brick)

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and walls collision
        if self._ball.position.x <= self._ball.radius or self._ball.position.x >= self._screen_width - self._ball.radius:
            self._ball.bounce(horizontal=True)
        if self._ball.position.y <= self._ball.radius:
            self._ball.bounce(vertical=True)
            
        # Ball and paddle collision
        if check_collision(self._ball.rect, self._paddle.rect):
            # Determine bounce direction based on where ball hits paddle
            horizontal_bounce, vertical_bounce = calculate_bounce_direction(
                self._ball.rect, self._paddle.rect
            )
            self._ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Ball and bricks collision
        bricks_to_remove = []
        for brick in self._bricks:
            if not brick.is_destroyed and check_collision(self._ball.rect, brick.rect):
                # Determine bounce direction based on where ball hits brick
                horizontal_bounce, vertical_bounce = calculate_bounce_direction(
                    self._ball.rect, brick.rect
                )
                self._ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                # Destroy the brick
                brick.destroy()
                bricks_to_remove.append(brick)
                
                # Update score
                self._score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self._bricks.remove(brick)
            
        # Check win condition
        if self._score.is_win(len([b for b in self._bricks if b.is_destroyed]), len(self._bricks)):
            self._game_won = True
            self._game_over = True

    def _handle_input(self) -> None:
        """Process player input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self._paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and life tracking."""
        # Move the ball
        self._ball.move()
        
        # Check if ball is out of bounds (below screen)
        if self._ball.position.y > self._screen_height:
            self._lives -= 1
            if self._lives <= 0:
                self._game_over = True
            else:
                # Reset ball position
                self._ball = Ball(self._screen_width // 2, self._screen_height - 100)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop, including input processing,
        updating game state, collision detection, and rendering.
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Handle collisions
            self._handle_collisions()
            
            # Clear screen
            screen.fill((0, 0, 0))
            
            # Draw game objects
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self._ball.position.x), int(self._ball.position.y)), 
                int(self._ball.radius)
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen, 
                (255, 255, 255), 
                self._paddle.rect
            )
            
            # Draw bricks
            for brick in self._bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(
                        screen, 
                        brick.color, 
                        brick.rect
                    )
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            clock.tick(60)
            
        # Game over screen
        if self._game_won:
            print("Congratulations! You won!")
        else:
            print("Game Over! Try again.")
            
        # Quit Pygame
        pygame.quit()