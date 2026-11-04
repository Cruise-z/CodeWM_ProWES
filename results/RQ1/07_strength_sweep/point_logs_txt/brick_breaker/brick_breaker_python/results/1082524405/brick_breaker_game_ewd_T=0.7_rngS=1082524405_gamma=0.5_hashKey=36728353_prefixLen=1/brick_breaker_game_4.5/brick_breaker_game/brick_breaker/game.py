"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities.
    
    This class handles the main game loop, entity updates, collision detection,
    and game state management including scoring and win/loss conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): The width of the game screen. Defaults to 800.
            screen_height (int): The height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Set total bricks for scoring
        self.score.set_total_bricks(rows * cols)
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_collisions(self) -> None:
        """Handle all collisions between game entities."""
        # Get rectangles for collision checks
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        # Check ball-paddle collision
        if check_collision(ball_rect, paddle_rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(ball_rect, paddle_rect)
            if horizontal_bounce:
                self.ball.bounce(horizontal=True)
            if vertical_bounce:
                self.ball.bounce(vertical=True)
        
        # Check ball-brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal during iteration
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    # Handle collision
                    horizontal_bounce, vertical_bounce = handle_ball_brick_collision(ball_rect, brick_rect)
                    if horizontal_bounce:
                        self.ball.bounce(horizontal=True)
                    if vertical_bounce:
                        self.ball.bounce(vertical=True)
                    
                    # Destroy brick and update score
                    brick.destroy()
                    self.score.increment_bricks_destroyed()
                    self.score.update(10)
                    break  # Only process one collision per frame

    def _update_entities(self) -> None:
        """Update all game entities."""
        # Move the ball
        self.ball.move()
        
        # Keep paddle within screen bounds
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Handle collisions
        self._handle_collisions()
        
        # Handle ball bouncing off walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle ball falling below paddle (lose condition)
        if self.ball.y - self.ball.radius > self.screen_height:
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height // 2)

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A success message when the game finishes.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Update game state
            self._update_entities()
            
            # Check win condition
            if self.score.is_game_won():
                running = False
            
            # Drawing code would go here in a full implementation
            # For now, we just update and continue
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()
        return "Game finished successfully"