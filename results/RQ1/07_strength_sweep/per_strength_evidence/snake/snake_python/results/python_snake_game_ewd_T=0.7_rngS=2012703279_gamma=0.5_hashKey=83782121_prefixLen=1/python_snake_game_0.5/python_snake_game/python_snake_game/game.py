"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the game loop and manages game state.
    
    This class handles the initialization of game components, the main game loop,
    input processing, and the overall game flow control.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            initial_snake_position: Initial position of the snake's head
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._initial_snake_position = initial_snake_position
        
        # Initialize game components
        self._snake = Snake(initial_snake_position)
        self._food = Food()
        self._collision = Collision()
        
        # Game state
        self._running = False
        self._score = 0
        self._game_over = False
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food((screen_width, screen_height), self._snake.segments)

    def _handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Processes pygame events to detect arrow key presses and updates
        the snake's intended direction accordingly.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
                elif event.key == pygame.K_r and self._game_over:
                    self._reset_game()

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check all collisions
        collisions = self._collision.check_all_collisions(
            self._snake, 
            self._food, 
            (self._screen_width, self._screen_height)
        )
        
        # Handle snake-food collision
        if collisions["snake_food"]:
            self._snake.grow()
            self._food.consume()
            self._score += 10
            self._food.generate_food(
                (self._screen_width, self._screen_height), 
                self._snake.segments
            )
        
        # Handle boundary collision
        if collisions["snake_boundary"]:
            self._game_over = True
            
        # Handle self collision
        if collisions["snake_self"]:
            self._game_over = True

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, score, and game over message.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0), 
                pygame.Rect(segment[0], segment[1], 20, 20)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen, 
                (255, 0, 0), 
                pygame.Rect(self._food.position[0], self._food.position[1], 20, 20)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 20))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input, updating
        game state, rendering graphics, and managing the game lifecycle.
        """
        self._running = True
        
        while self._running:
            self._handle_input()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(10)  # Control game speed

    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the game state and prepares for a new game session.
        """
        self._snake.reset(self._initial_snake_position)
        self._food.reset()
        self._score = 0
        self._game_over = False
        self._food.generate_food((self._screen_width, self._screen_height), self._snake.segments)

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score as integer
        """
        return self._score

    def is_game_over(self) -> bool:
        """
        Check if the game is currently over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over

    def quit(self) -> None:
        """
        Quit the game and clean up resources.
        
        Should be called when exiting the game to properly shut down Pygame.
        """
        pygame.quit()