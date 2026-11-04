"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score system.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game lifecycle, including initialization,
    updating game state, handling events, and rendering the game.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default or specified screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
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
        
        # Game state
        self.running = False
        
        # Initialize game components
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game parameters
        self.max_balls = 3
        self.balls_lost = 0
        self.bricks_destroyed = 0
        self.total_bricks = len(self.bricks)

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                brick = Brick(x, y, brick_width, brick_height)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """Handle Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check if ball is out of bounds (bottom of screen)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.balls_lost += 1
            # Reset ball position
            self.ball = Ball()
            
        # Handle ball collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
                self.ball.rect, self.paddle.rect
            )
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Handle ball collision with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal during iteration
            if brick.alive and check_collision(self.ball.rect, brick.rect):
                # Handle collision with brick
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect, brick.rect
                )
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                # Destroy brick and update score
                brick.destroy()
                self.bricks_destroyed += 1
                self.score.update(10)
                
                # Remove destroyed brick from list
                self.bricks.remove(brick)
                
        # Handle paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move_left()
        if keys[pygame.K_RIGHT]:
            self.paddle.move_right()

    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw balls remaining
        balls_text = font.render(f"Balls: {self.max_balls - self.balls_lost}", True, (255, 255, 255))
        self.screen.blit(balls_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game's execution flow, handling events,
        updating game state, and rendering graphics.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Check win/loss conditions
            if self.score.is_win(self.bricks_destroyed, self.total_bricks):
                print("Congratulations! You win!")
                self.running = False
            elif self.score.is_loss(self.balls_lost, self.max_balls):
                print("Game Over! You lose.")
                self.running = False
            
            # Update game state
            self._update()
            
            # Render graphics
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)