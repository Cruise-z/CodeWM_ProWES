"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, entity updates, collision detection,
    and game state transitions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen in pixels
            screen_height (int): Height of the game screen in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Ball = None
        self.paddle: Paddle = None
        self.bricks: List[Brick] = []
        self.score: Score = None
        self.running = False
        
        # Initialize Pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
    def _initialize_entities(self) -> None:
        """Initialize game entities with default positions and values."""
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
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
        # Initialize score
        self.score = Score()
        
    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
            
    def _update_ball(self) -> None:
        """Update ball position and handle wall collisions."""
        self.ball.move()
        
        # Wall collision detection
        ball_rect = self.ball.get_rect()
        
        # Left and right walls
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Top wall
        if ball_rect[1] <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall (lose condition)
        if ball_rect[1] + ball_rect[3] >= self.screen_height:
            # In a real game, this would trigger a game over
            pass
            
    def _check_collisions(self) -> None:
        """Check for collisions between entities and respond appropriately."""
        ball_rect = self.ball.get_rect()
        
        # Check collision with paddle
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    brick.destroy()
                    break  # Only process one collision per frame
                    
    def _update_score(self) -> None:
        """Update the game score based on destroyed bricks."""
        self.score.update(self.bricks)
        
    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        ball_rect = self.ball.get_rect()
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(ball_rect[0] + ball_rect[2] / 2), int(ball_rect[1] + ball_rect[3] / 2)),
            int(ball_rect[2] / 2)
        )
        
        # Draw paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            paddle_rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick_rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def _check_game_end_conditions(self) -> bool:
        """
        Check if the game has ended (win or lose).
        
        Returns:
            bool: True if game should end, False otherwise
        """
        # Check win condition
        if self.score.is_game_won():
            return True
            
        # Check lose condition (ball falls below paddle)
        ball_rect = self.ball.get_rect()
        if ball_rect[1] + ball_rect[3] >= self.screen_height:
            return True
            
        return False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game entities, processes input,
        updates game state, and renders the display until the game ends.
        """
        self._initialize_entities()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_ball()
            self._check_collisions()
            self._update_score()
            
            # Draw everything
            self._draw_entities()
            
            # Cap the frame rate
            self.clock.tick(60)
            
            # Check for end conditions
            if self._check_game_end_conditions():
                self.running = False
                
        # Clean up
        pygame.quit()