"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self):
        """Initialize the game components."""
        # Initialize Pygame
        pygame.init()
        
        # Screen dimensions
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Colors
        self.bg_color = (0, 0, 0)
        self.white = (255, 255, 255)
        
        # Game elements
        self.ball = Ball((400, 300), (4, -4), 10)
        self.paddle = Paddle((360, 550), 80, 10)
        self.bricks: List[Brick] = []
        self.score = Score(0)
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = True
        self.clock = pygame.time.Clock()
        
    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick((x, y), brick_width, brick_height, (255, 0, 0))
                self.bricks.append(brick)
                
    def update(self) -> bool:
        """Update game state and handle collisions.
        
        Returns:
            bool: True if game should continue, False if game over
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        if not self.running:
            return False
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (with keyboard input)
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Ensure paddle stays within screen bounds
        self.paddle.set_bounds(0, self.screen_width)
        
        # Check collisions
        self._check_collisions()
        
        # Check win condition
        if self.score.is_win(
            sum(1 for brick in self.bricks if brick.destroyed),
            len(self.bricks)
        ):
            self.running = False
            return False
            
        return True
        
    def _check_collisions(self) -> None:
        """Check for collisions between game elements."""
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
                self.ball.rect, 
                self.paddle.rect
            )
            if vertical_bounce:
                self.ball.bounce(vertical=True)
                
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.score.update(10)
                
                # Determine bounce direction
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect,
                    brick.rect
                )
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
        # Wall collisions
        if self.ball.position[0] <= self.ball.radius or \
           self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
            
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Bottom wall - lose a life
        if self.ball.position[1] >= self.screen_height - self.ball.radius:
            self.running = False
            
    def render(self) -> None:
        """Render the game state."""
        self.screen.fill(self.bg_color)
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.white,
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.white,
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, self.white)
        self.screen.blit(score_text, (10, 10))
        
        pygame.display.flip()
        
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result message of the game.
        """
        while self.running:
            self.update()
            self.render()
            self.clock.tick(60)
            
        pygame.quit()
        
        # Return appropriate message
        if self.score.is_win(
            sum(1 for brick in self.bricks if brick.destroyed),
            len(self.bricks)
        ):
            return "You Win!"
        else:
            return "Game Over"