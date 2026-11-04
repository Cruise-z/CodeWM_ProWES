"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game loop, handles user input,
    updates game state, and renders the game screen.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size: Tuple[int, int] = (screen_width, screen_height)
        self.segment_size = 20
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self.snake = Snake((screen_width // 2, screen_height // 2), self.segment_size)
        self.food = Food(self.grid_size, self.segment_size)
        self.collision = Collision(self.grid_size, self.segment_size)
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        self.score = 0

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method handles the game loop, including event processing,
        updating game state, and rendering the display.
        
        Returns:
            A string indicating the final game status:
            - "quit" if the user closed the window
            - "game_over" if the game ended due to collision
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        return "game_over"

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction if valid key pressed
        if key in directions:
            self.snake.change_direction(directions[key])

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions,
        and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_type = self.collision.check_collision(self.snake, self.food)
        
        # Handle different collision types
        if collision_type == "food":
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
        elif collision_type == "boundary" or collision_type == "self":
            # End the game on boundary or self collision
            self.running = False

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_positions():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update the display
        pygame.display.flip()