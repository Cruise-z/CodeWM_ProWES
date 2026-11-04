"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including setup, update, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()
        
        # Game state
        self.lives = 3
        self.running = False

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick((x, y)))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Control frame rate
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game this would respond to input)
        self.paddle.move(0)
        self.paddle.clamp_to_bounds(self.screen_width)
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_win(
            sum(1 for brick in self.bricks if brick.destroyed),
            len(self.bricks)
        ):
            # In a real game, this would trigger a win screen
            pass

    def _handle_collisions(self) -> None:
        """Handle all collision scenarios."""
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                
        # Ball and wall collisions (left/right/top)
        if (self.ball.position[0] - self.ball.radius <= 0 or 
            self.ball.position[0] + self.ball.radius >= self.screen_width):
            self.ball.bounce(horizontal=True)
            
        if self.ball.position[1] - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball falls below paddle (lose a life)
        if self.ball.position[1] + self.ball.radius >= self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                # Game over logic would go here
                self.running = False
            else:
                # Reset ball position
                self.ball.position = [self.screen_width // 2, self.screen_height // 2]
                self.ball.velocity = [4, -4]

    def _render(self, screen: pygame.Surface) -> None:
        """Render all game elements to the screen."""
        screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        screen.blit(lives_text, (10, 50))
        
        pygame.display.flip()