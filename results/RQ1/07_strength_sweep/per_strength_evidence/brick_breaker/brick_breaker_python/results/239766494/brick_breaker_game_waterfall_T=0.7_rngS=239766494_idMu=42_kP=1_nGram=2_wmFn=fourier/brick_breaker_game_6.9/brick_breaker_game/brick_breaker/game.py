"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, update, and rendering."""

    def __init__(self):
        """Initialize the game with all required components."""
        # Initialize Pygame
        pygame.init()
        
        # Game constants
        self.screen_width = 800
        self.screen_height = 600
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball((400, 300), (4, -4))
        self.paddle = Paddle((360, 550))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.bricks_destroyed = 0
        self.running = True
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, self.screen_width)

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                brick = Brick((x, y))
                self.bricks.append(brick)

    def update(self) -> bool:
        """Update game state and handle collisions.
        
        Returns:
            True if the game should continue, False if game over
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
        
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within bounds
        self.paddle.set_bounds(0, self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.position[0] <= self.ball.radius or self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Handle ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                brick.destroy()
                self.bricks_destroyed += 1
                self.score.update(10)
                break
                
        # Check if ball is out of bounds (lose a life)
        if self.ball.position[1] > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball = Ball((400, 300), (4, -4))
                
        # Check win condition
        if self.score.is_win(self.bricks_destroyed, len(self.bricks)):
            self.running = False
            
        return self.running

    def render(self) -> None:
        """Render the current game state."""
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
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: "win" if player wins, "lose" if player loses
        """
        clock = pygame.time.Clock()
        
        while self.running:
            self.update()
            self.render()
            clock.tick(60)
            
        pygame.quit()
        
        if self.score.is_win(self.bricks_destroyed, len(self.bricks)):
            return "win"
        else:
            return "lose"