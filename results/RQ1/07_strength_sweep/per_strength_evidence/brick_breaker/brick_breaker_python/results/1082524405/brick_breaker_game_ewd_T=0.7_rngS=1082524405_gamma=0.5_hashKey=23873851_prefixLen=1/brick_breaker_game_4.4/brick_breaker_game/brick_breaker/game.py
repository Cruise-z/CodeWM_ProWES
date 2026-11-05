"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional, Tuple

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._ball = Ball()
        self._paddle = Paddle()
        self._bricks: List[Brick] = []
        self._score = Score()
        self._initialize_bricks()

    @property
    def ball(self) -> Ball:
        """Get the game ball."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game paddle."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the score tracker."""
        return self._score

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        # Clear existing bricks
        self._bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_rows = 5
        brick_cols = 10
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        # Create bricks in a grid pattern
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick((x, y), brick_width, brick_height)
                self._bricks.append(brick)

    def _handle_collisions(self) -> None:
        """Handle collisions between the ball, paddle, and bricks."""
        # Check collision with paddle
        ball_rect = (self._ball.position[0] - self._ball.radius,
                     self._ball.position[1] - self._ball.radius,
                     self._ball.radius * 2,
                     self._ball.radius * 2)
        
        paddle_rect = (self._paddle.position[0],
                       self._paddle.position[1],
                       self._paddle.width,
                       self._paddle.height)
        
        if check_collision(ball_rect, paddle_rect):
            # Bounce ball off paddle (simple vertical bounce)
            self._ball.bounce((0, -1))
            
        # Check collision with bricks
        for brick in self._bricks:
            if brick.is_destroyed:
                continue
                
            brick_rect = (brick.position[0],
                          brick.position[1],
                          brick.width,
                          brick.height)
            
            if check_collision(ball_rect, brick_rect):
                brick.destroy()
                self._ball.bounce((0, -1))  # Bounce upward
                break  # Only handle first collision per frame

    def _update_game_state(self) -> bool:
        """Update the game state and return whether the game should continue.

        Returns:
            True if the game should continue, False if the game is over.
        """
        # Move the ball
        self._ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score
        self._score.update(self._bricks)
        
        # Check win condition
        if self._score.is_win(len(self._bricks)):
            return False
            
        # Check if ball is out of bounds (simple loss condition)
        if self._ball.position[1] > self._screen_height:
            return False
            
        return True

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            A string describing the outcome of the game.
        """
        # Initialize pygame
        pygame.init()
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self._paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self._paddle.move(1)
                
            # Update game state
            if not self._update_game_state():
                running = False
                
            # Draw everything (for visualization)
            screen.fill((0, 0, 0))  # Fill screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                              (int(self._ball.position[0]), int(self._ball.position[1])), 
                              self._ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), 
                           (self._paddle.position[0], self._paddle.position[1], 
                            self._paddle.width, self._paddle.height))
            
            # Draw bricks
            for brick in self._bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(screen, (255, 0, 0), 
                                   (brick.position[0], brick.position[1], 
                                    brick.width, brick.height))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
            
        # Clean up
        pygame.quit()
        
        # Return appropriate message based on win/loss
        if self._score.is_win(len(self._bricks)):
            return "Congratulations! You won the game!"
        else:
            return "Game Over! Try again."