"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game screen.
    """
    
    def __init__(self, board_width: int = 20, board_height: int = 15) -> None:
        """
        Initialize the Game with board dimensions.
        
        Args:
            board_width: The width of the game board in cells
            board_height: The height of the game board in cells
        """
        self._board_width: int = board_width
        self._board_height: int = board_height
        self._snake: Snake = Snake((board_width // 2, board_height // 2))
        self._food: Food = Food(board_width, board_height)
        self._collision: Collision = Collision(board_width, board_height)
        self._score: int = 0
        self._game_over: bool = False
        self._clock: pygame.time.Clock = pygame.time.Clock()
        self._screen: pygame.Surface = None
        
        # Initialize pygame display
        pygame.display.set_mode((board_width * 20, board_height * 20))
        self._screen = pygame.display.get_surface()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game execution cycle including:
        - Processing user input
        - Updating game state
        - Checking collisions
        - Rendering the game screen
        - Handling game over conditions
        """
        # Set up the game window
        pygame.display.set_caption("Python Snake Game")
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
        
        # Display final score
        font = pygame.font.Font(None, 36)
        text = font.render(f"Game Over! Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(text, (self._board_width * 10 - 100, self._board_height * 10))
        pygame.display.flip()
        
        # Wait a moment before quitting
        pygame.time.wait(2000)
    
    def _update_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method:
        - Moves the snake
        - Checks for collisions
        - Handles food consumption and generation
        - Updates score
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_type == "FOOD":
            # Snake ate food
            self._snake.grow()
            self._score += 10
            self._food.generate_food()
        elif collision_type == "WALL" or collision_type == "SELF":
            # Game over condition
            self._game_over = True
        
        # Clear the screen
        self._screen.fill((0, 0, 0))
    
    def _render(self) -> None:
        """
        Render the game elements to the screen.
        
        Draws the snake and food on the game board.
        """
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(self._food.position[0] * 20, self._food.position[1] * 20, 20, 20)
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score of the game
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over