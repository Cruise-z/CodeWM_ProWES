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
        self.lives = 3
        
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
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for rows
                if row < 2:
                    color = (255, 0, 0)  # Red
                elif row < 4:
                    color = (255, 255, 0)  # Yellow
                else:
                    color = (0, 255, 0)  # Green
                    
                self.bricks.append(Brick((x, y), brick_width, brick_height, color))

    def update(self) -> bool:
        """Update game state and handle collisions.
        
        Returns:
            True if the game should continue, False if game over
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                return False
        
        # Move paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Set paddle bounds
        self.paddle.set_bounds(0, self.screen_width)
        
        # Move ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.position[0] <= self.ball.radius or self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Ball collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
            
        # Ball collision with bricks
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
            
        # Check if ball is out of bounds
        if self.ball.position[1] > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
                return False
            # Reset ball position
            self.ball = Ball((400, 300), (4, -4), 10)
            
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            self.running = False
            return False
            
        return True

    def render(self) -> None:
        """Render the game state."""
        # Clear screen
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
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, self.white)
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run ("win", "lose", or "quit")
        """
        while self.running:
            # Update game state
            if not self.update():
                break
                
            # Render the frame
            self.render()
            
            # Control frame rate
            self.clock.tick(60)
            
        # Return game result
        if self.lives <= 0:
            return "lose"
        elif self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            return "win"
        else:
            return "quit"