"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
collision detection, and score management.
"""

from typing import List, Tuple
import pygame

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_ball_brick_collision, resolve_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates entities, handles collisions,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Assign different point values based on row
                points = 10 * (row + 1)
                brick = Brick(x, y, brick_width, brick_height, points)
                self.bricks.append(brick)

    def handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        Checks for collisions between the ball and bricks/paddle,
        then resolves them appropriately.
        """
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                resolve_ball_brick_collision(self.ball, brick)
                self.score.update(brick.points)
                self.score.increment_bricks_destroyed()
                break  # Only process one collision per frame to avoid multiple brick hits
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            resolve_ball_paddle_collision(self.ball, self.paddle)
        
        # Check wall collisions
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # In a full implementation, this would trigger a life loss
            # For now, we'll just reset the ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = 5.0

    def update_score(self) -> None:
        """
        Update the score display.
        
        This method could be extended to update UI elements or 
        trigger game state changes based on score.
        """
        pass  # Currently handled in handle_collisions

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution cycle, including
        event processing, updating game state, and rendering.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.ball.move()
            self.handle_collisions()
            
            # Check win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
            
            # Render everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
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
                (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                    )
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()