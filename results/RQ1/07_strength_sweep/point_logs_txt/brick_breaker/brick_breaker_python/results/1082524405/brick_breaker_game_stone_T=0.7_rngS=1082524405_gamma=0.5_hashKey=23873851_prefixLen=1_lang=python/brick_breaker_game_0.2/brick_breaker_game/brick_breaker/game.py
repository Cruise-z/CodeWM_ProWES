"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game loop, entity interactions, and game state
    including ball movement, paddle control, brick destruction, and scoring.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen, defaults to 800
            screen_height (int): Height of the game screen, defaults to 600
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
    def _initialize_entities(self) -> None:
        """Initialize game entities with default positions and states."""
        # Create ball at center of screen
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle at bottom center
        self.paddle = Paddle(
            x=(self.screen_width - 80) // 2,
            y=self.screen_height - 30
        )
        
        # Create bricks in a grid pattern
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
        # Initialize score
        self.score = Score()
        
    def _handle_input(self) -> None:
        """Handle user input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move('right', self.screen_width)
            
    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # In a full implementation, this would trigger a life loss
            pass
            
        # Check paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check brick collisions
        for brick in self.bricks:
            if brick.destroyed:
                continue
                
            brick_rect = brick.get_rect()
            if check_collision(ball_rect, brick_rect):
                collision_dir = get_collision_direction(ball_rect, brick_rect)
                self.ball.bounce(collision_dir)
                brick.destroy()
                break  # Only handle one collision per frame
                
        # Update score
        self.score.update(self.bricks)
        
    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Clear screen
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
            (0, 255, 0),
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
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game has ended
        """
        self.running = True
        self._initialize_entities()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_entities()
            
            # Cap the frame rate
            self.clock.tick(60)
            
            # Check win condition
            if self.score.is_win():
                self.running = False
                
        # Clean up pygame
        pygame.quit()
        return "Game ended"