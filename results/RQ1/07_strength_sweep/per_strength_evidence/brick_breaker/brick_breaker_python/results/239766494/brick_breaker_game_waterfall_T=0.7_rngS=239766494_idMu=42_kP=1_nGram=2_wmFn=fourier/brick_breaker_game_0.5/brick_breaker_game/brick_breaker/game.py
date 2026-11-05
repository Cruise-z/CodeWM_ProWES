"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updates, and rendering.
    
    Attributes:
        ball (Ball): The game ball entity.
        paddle (Paddle): The player-controlled paddle.
        bricks (List[Brick]): List of bricks in the game.
        score (Score): The game score tracker.
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        running (bool): Flag indicating if the game is running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        self.running = True
        
        # Set initial ball velocity
        self.ball.set_velocity(3.0, -3.0)
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen)
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        self._ai_paddle_move()
        
        # Check collisions
        self._check_collisions()
        
        # Check win condition
        if self.score.is_win(
            len([b for b in self.bricks if not b.exists]),
            len(self.bricks)
        ):
            print("You Win!")
            self.running = False

    def _ai_paddle_move(self) -> None:
        """Simple AI to move the paddle towards the ball."""
        ball_x, _ = self.ball.get_position()
        paddle_x, _ = self.paddle.get_position()
        
        if ball_x < paddle_x:
            self.paddle.move(-1)
        elif ball_x > paddle_x:
            self.paddle.move(1)

    def _check_collisions(self) -> None:
        """Check for collisions between game entities."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break
        
        # Ball falls below paddle (lose a life)
        if self.ball.y > self.screen_height:
            print("Game Over")
            self.running = False

    def _render(self, screen) -> None:
        """Render the game state to the screen."""
        screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        pygame.display.flip()