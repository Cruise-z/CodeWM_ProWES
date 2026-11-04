"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game objects.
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
    
    This class manages the game state, initializes entities, runs the main loop,
    and handles game events and interactions.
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
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state variables
        self.running = False
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Initialize game entities
        self._initialize_game_entities()

    def _initialize_game_entities(self) -> None:
        """Initialize all game entities with default positions and properties."""
        # Create the ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create the paddle
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=colors[row % len(colors)]
                )
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updating game state,
        and rendering the game screen until the game is exited.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                self.paddle.move('right')
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle wall collisions
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top <= 0:
                self.ball.bounce('vertical')
            
            # Handle paddle collision
            collision_type = handle_ball_paddle_collision(self.ball, self.paddle)
            if collision_type != 'none':
                self.ball.bounce(collision_type)
            
            # Handle brick collisions
            for brick in self.bricks:
                if not brick.destroyed:
                    collision_type = handle_ball_brick_collision(self.ball, brick)
                    if collision_type != 'none':
                        self.ball.bounce(collision_type)
                        brick.destroy()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check for win condition
            if self.score.is_win():
                print("Congratulations! You Win!")
                self.running = False
            
            # Check for loss condition (ball goes below paddle)
            if self.ball.rect.bottom > self.screen_height:
                print("Game Over! Ball lost.")
                self.running = False
            
            # Draw everything
            self._draw()
            
            # Control the frame rate
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()

    def _draw(self) -> None:
        """Draw all game entities on the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()