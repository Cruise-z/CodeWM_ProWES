"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
collision detection, and score management.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.

    This class manages the game's main loop, updates game entities,
    handles collisions, and tracks the score.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.

        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100,
            height=20
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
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
                brick = Brick(x, y, brick_width, brick_height, points=10)
                self.bricks.append(brick)
    
    def run(self) -> None:
        """
        Run the main game loop.

        This method initializes the game state, processes events,
        updates game entities, checks for collisions, and renders the game.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            # Update game entities
            self.paddle.move(direction)
            self.ball.move()
            
            # Check for collisions
            self._handle_collisions()
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()
    
    def _handle_collisions(self) -> None:
        """Handle all collision detection and response."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(ball_rect, paddle_rect)
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            brick_rect = brick.get_rect()
            
            if check_collision(ball_rect, brick_rect):
                # Determine bounce direction
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(ball_rect, brick_rect)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                # Destroy brick and update score
                brick.destroy()
                self.score.update(brick.points)
                break  # Only handle one collision per frame for simplicity
                
        # Check for loss condition (ball falls below paddle)
        if self.ball.y - self.ball.radius > self.screen_height:
            # In a real game, this would trigger a loss state
            pass
    
    def _draw(self) -> None:
        """Draw all game elements to the screen."""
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
            pygame.Rect(
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Update display
        pygame.display.flip()