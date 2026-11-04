"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self):
        """Initialize the game components."""
        # Initialize Pygame
        pygame.init()
        
        # Game constants
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball((400, 300), (5, -5))
        self.paddle = Paddle((360, 550))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up bricks
        self._setup_bricks()
        
        # Game state
        self.running = True
        self.clock = pygame.time.Clock()
        
    def _setup_bricks(self) -> None:
        """Set up the brick layout."""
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
                brick = Brick((x, y))
                self.bricks.append(brick)
                
    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            True if the game should continue, False if it should stop.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        if not self.running:
            return False
            
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Ensure paddle stays within screen bounds
        self.paddle.set_bounds(0, self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check collisions
        # Wall collisions
        if self.ball.position[0] <= self.ball.radius or self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check if ball went below the paddle (lose a life)
        if self.ball.position[1] > self.screen_height:
            # Reset ball position
            self.ball = Ball((400, 300), (5, -5))
            
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            self.running = False
            return False
            
        return True
        
    def render(self) -> None:
        """Render the game state."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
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
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run.
        """
        while self.running:
            self.update()
            self.render()
            self.clock.tick(60)
            
        pygame.quit()
        return "Game completed"