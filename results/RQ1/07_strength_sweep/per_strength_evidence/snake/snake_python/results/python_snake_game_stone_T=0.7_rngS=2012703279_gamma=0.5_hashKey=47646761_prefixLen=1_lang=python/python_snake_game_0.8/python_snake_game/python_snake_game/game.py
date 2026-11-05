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
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, updates game elements, and handles
    the main game loop execution.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each game segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake((screen_width // 2, screen_height // 2), segment_size)
        self.food = Food(segment_size)
        self.collision = Collision(segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize pygame display
        pygame.display.set_mode((screen_width, screen_height))
    
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection, and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        head_pos = self.snake.head
        snake_segments = self.snake.get_segments()
        food_pos = self.food.get_position()
        
        # Check wall collision
        if self.collision.check_wall_collision(
            head_pos, self.screen_width, self.screen_height
        ):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(head_pos, snake_segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_food_collision(head_pos, food_pos):
            # Consume food
            self.food.consume()
            # Grow snake
            self.snake.grow()
            # Increase score
            self.score += 10
            # Generate new food
            self.food.generate_food(
                self.screen_width, self.screen_height, snake_segments
            )
    
    def render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_eaten():
            food_pos = self.food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize pygame clock
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self.game_over:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            screen = pygame.display.get_surface()
            self.render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    return "quit"
        
        # Game over handling
        if self.game_over:
            # Display game over message
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            
            screen = pygame.display.get_surface()
            screen.blit(game_over_text, (self.screen_width//2 - 150, self.screen_height//2 - 50))
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)
            return "game_over"
        
        return "quit"