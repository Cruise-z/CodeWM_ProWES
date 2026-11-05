"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    This class manages the game state, handles user input,
    updates game entities, and determines game outcomes.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 grid_size: Tuple[int, int] = (40, 30)) -> None:
        """
        Initialize the game with screen and grid dimensions.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
        """
        self.screen_size = screen_size
        self.grid_size = grid_size
        self.segment_size = 20
        
        # Initialize game entities
        self.snake = Snake(
            initial_position=(grid_size[0] // 2 * self.segment_size, 
                             grid_size[1] // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food = Food(grid_size, self.segment_size)
        self.collision = Collision(grid_size, self.segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Setup screen
        self.screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Generate initial food
        self.food.generate_food(self.snake.segments)

    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()

    def update(self) -> None:
        """
        Update game state for one frame.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check collisions
        head = self.snake.head
        segments = self.snake.segments
        food_pos = self.food.position
        
        # Check wall collision
        if self.collision.check_wall_collision(head):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(head, food_pos):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food(self.snake.segments)
            self.score += 1

    def draw(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self.food.position[0], self.food.position[1], 
                       self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_size[0]//2, self.screen_size[1]//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_size[0]//2, self.screen_size[1]//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()

    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake.reset(
            (self.grid_size[0] // 2 * self.segment_size, 
             self.grid_size[1] // 2 * self.segment_size)
        )
        self.food.generate_food(self.snake.segments)
        self.score = 0
        self.game_over = False

    def run_game(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update()
            self.draw()
            self.clock.tick(10)  # Control game speed

    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self.score

    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self.game_over