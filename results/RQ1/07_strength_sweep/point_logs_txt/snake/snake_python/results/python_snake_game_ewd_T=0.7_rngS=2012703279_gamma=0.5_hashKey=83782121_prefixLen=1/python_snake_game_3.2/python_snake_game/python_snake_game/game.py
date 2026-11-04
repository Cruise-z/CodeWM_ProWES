"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game screen.
    """

    def __init__(self, grid_width: int = 50, grid_height: int = 50, 
                 cell_size: int = 10, fps: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
            cell_size: Size of each grid cell in pixels
            fps: Frames per second for the game loop
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._fps = fps
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction,
        preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_type == "WALL" or collision_type == "SELF":
            self._game_over = True
        elif collision_type == "FOOD":
            # Grow the snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game window.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self._food.position[0] * self._cell_size,
                    self._food.position[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the result of the game ('GAME_OVER')
        """
        # Generate initial food
        self._food.generate_food(self._snake.segments)
        
        # Main game loop
        while not self._game_over:
            # Handle user input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(self._fps)
        
        # Game over - display final score
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("GAME OVER", True, (255, 255, 255))
        score_text = font.render(f"Final Score: {self._score}", True, (255, 255, 255))
        
        # Center text on screen
        game_over_rect = game_over_text.get_rect(
            center=(self._grid_width * self._cell_size // 2,
                   self._grid_height * self._cell_size // 2 - 20)
        )
        score_rect = score_text.get_rect(
            center=(self._grid_width * self._cell_size // 2,
                   self._grid_width * self._cell_size // 2 + 20)
        )
        
        # Draw game over text
        self._screen.blit(game_over_text, game_over_rect)
        self._screen.blit(score_text, score_rect)
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(3000)
        
        return "GAME_OVER"

    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the game state and prepares for a new game.
        """
        self._snake.reset()
        self._food.reset()
        self._game_over = False
        self._score = 0
        self._food.generate_food(self._snake.segments)