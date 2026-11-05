"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game state, including initializing game entities,
running the main game loop, and handling game events.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the overall game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions and game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(x=screen_width // 2, y=screen_height // 2, radius=10)
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100,
            height=20
        )
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.lives = 3
        self.running = False

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate hit points for different colored bricks
                hit_points = row // 2 + 1
                self.bricks.append(Brick(x, y, brick_width, brick_height, hit_points))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball-paddle collision
        if (self.ball.y + self.ball.radius >= self.paddle.y and
            self.ball.y - self.ball.radius <= self.paddle.y + self.paddle.height and
            self.ball.x >= self.paddle.x and
            self.ball.x <= self.paddle.x + self.paddle.width):
            self.ball.bounce('vertical')
            
        # Ball-brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed:
                if check_collision(
                    self.ball.x, self.ball.y, self.ball.radius,
                    brick.x, brick.y, brick.width, brick.height
                ):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    self.score.update(10 * brick.hit_points)
                    
                    if brick.is_destroyed:
                        bricks_to_remove.append(brick)
                        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)

    def _check_game_over(self) -> bool:
        """Check if the game should end (win or lose conditions).

        Returns:
            True if the game should end, False otherwise
        """
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if b.is_destroyed]), len(self.bricks)):
            return True
            
        # Check lose condition
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                return True
                
        return False

    def _reset_ball_position(self) -> None:
        """Reset the ball to the center of the screen."""
        self.ball.x = self.screen_width // 2
        self.ball.y = self.screen_height // 2
        self.ball.speed_x = 5.0
        self.ball.speed_y = -5.0

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and runs the game until 
        the player wins, loses, or closes the window.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self.ball.move()
            self._handle_collisions()
            
            # Check if game over
            if self._check_game_over():
                # Reset ball position for next round if lives remain
                if self.lives > 0:
                    self._reset_ball_position()
                else:
                    self.running = False
                    
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), 
                           (int(self.paddle.x), int(self.paddle.y), 
                            int(self.paddle.width), int(self.paddle.height)))
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(screen, (255, 0, 0), 
                                   (int(brick.x), int(brick.y), 
                                    int(brick.width), int(brick.height)))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()